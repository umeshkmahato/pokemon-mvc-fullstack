import { useState, useEffect } from 'react';

export default function useInfiniteScroll(callback) {
  const [isFetching, setIsFetching] = useState(false);

  useEffect(() => {
    window.addEventListener('scroll', handleScroll);
    return () => window.removeEventListener('scroll', handleScroll);
  }, []);

  useEffect(() => {
    if (!isFetching) return;
    callback(() => setIsFetching(false));
  }, [isFetching, callback]);

  function handleScroll() {
    if (
      window.innerHeight + document.documentElement.scrollTop <
      document.documentElement.offsetHeight - 200
    ) {
      return;
    }
    setIsFetching(true);
  }

  return [isFetching, setIsFetching];
}
